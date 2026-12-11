package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogSoftwareFactoryStageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"catalogFlowId\":\"x\"" + "," + "\"checkpoint\":true" + ","
            + "\"enabled\":true" + "," + "\"foundationalFlowReference\":\"x\"" + "," + "\"key\":\"x\"" + ","
            + "\"manual\":true" + "," + "\"markMergeRequestsReady\":true" + "," + "\"metadata\":\"text\"" + ","
            + "\"status\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogSoftwareFactoryStageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.catalogFlowId());
        values.add(selector.checkpoint());
        values.add(selector.enabled());
        values.add(selector.foundationalFlowReference());
        values.add(selector.key());
        values.add(selector.manual());
        values.add(selector.markMergeRequestsReady());
        values.add(selector.metadata());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogSoftwareFactoryStageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogSoftwareFactoryStageSelectorImpl::new,
                GitLabAiCatalogSoftwareFactoryStageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, true, "x", "x", true, true, GitLabJson.of("text"), "x");
    }
}
