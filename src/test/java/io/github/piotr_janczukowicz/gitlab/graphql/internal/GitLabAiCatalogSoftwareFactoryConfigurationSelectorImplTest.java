package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryStageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogSoftwareFactoryConfigurationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"definitionVersion\":1" + "," + "\"maxFixRuns\":1" + "," + "\"planApprovedStatus\":\"x\"" + ","
                    + "\"reviewer\":\"x\"" + "," + "\"stages\":[{\"catalogFlowId\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(
            final GitLabAiCatalogSoftwareFactoryConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.definitionVersion());
        values.add(selector.maxFixRuns());
        values.add(selector.planApprovedStatus());
        values.add(selector.reviewer());
        values.add(selector.stages(GitLabAiCatalogSoftwareFactoryStageSelector::catalogFlowId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogSoftwareFactoryConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogSoftwareFactoryConfigurationSelectorImpl::new,
                GitLabAiCatalogSoftwareFactoryConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, "x", "x", List.of("x"));
    }
}
