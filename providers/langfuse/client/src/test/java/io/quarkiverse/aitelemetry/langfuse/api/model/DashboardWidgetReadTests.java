package io.quarkiverse.aitelemetry.langfuse.api.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import tools.jackson.databind.json.JsonMapper;

class DashboardWidgetReadTests {

    private final JsonMapper mapper = new JsonMapper();

    @Test
    void readsClassicWidgetWithNullDefinitionAndNoInvalidFlag() {
        var widget = mapper.readValue("""
                {"id":"classic","view":"observations","chartType":"NUMBER","definition":null}
                """, UnstableDashboardWidgetRead.class);

        assertThat(widget.getUnstableDashboardWidget())
                .returns("classic", UnstableDashboardWidget::getId)
                .returns(null, UnstableDashboardWidget::getDefinition);
    }

    @Test
    void readsMarkdownDefinition() {
        var widget = mapper.readValue("""
                {"definition":{"schemaVersion":1,"kind":"markdown","config":{"title":"Notes","content":"Saved text"}}}
                """, UnstableDashboardWidgetRead.class);

        assertThat(widget.getUnstableDashboardWidget()
                .getDefinition()
                .getUnstableMarkdownWidget()
                .getConfig()
                .getContent())
                .isEqualTo("Saved text");
    }

    @Test
    void readsMultiQueryDefinition() {
        var widget = mapper.readValue("""
                {"definition":{"schemaVersion":1,"kind":"multiQuery","config":{
                  "title":"Latency","description":"Average latency","display":{"chartType":"NUMBER"},
                  "queries":[{"id":"q1","label":"Latency","view":"observations","dimensions":[],"filters":[],
                    "metrics":[{"id":"avgLatency","measure":"latency","aggregation":"avg"}]}]
                }}}
                """, UnstableDashboardWidgetRead.class);

        assertThat(widget.getUnstableDashboardWidget()
                .getDefinition()
                .getUnstableMultiQueryWidget()
                .getConfig()
                .getDescription())
                .isEqualTo("Average latency");
    }

    @Test
    void readsMixedWidgetListUsingTheInvalidFlag() {
        var widgets = mapper.readValue("""
                {
                  "data": [
                    {"id":"valid","view":"observations","chartType":"NUMBER","invalid":false},
                    {"id":"invalid","view":"observations","chartType":"NUMBER","invalid":true}
                  ],
                  "meta":{"page":1,"limit":2,"totalItems":2,"totalPages":1}
                }
                """, UnstableDashboardWidgetList.class);

        assertThat(widgets.getData())
                .satisfiesExactly(
                        valid -> assertThat(valid.getUnstableDashboardWidget().getId()).isEqualTo("valid"),
                        invalid -> assertThat(invalid.getUnstableInvalidDashboardWidget().getId()).isEqualTo("invalid"));
    }
}
