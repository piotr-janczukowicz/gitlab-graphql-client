package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDefinitionStepSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdApplicationFlowDefinitionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"application\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"definition\":\"x\"" + ","
            + "\"definitionSteps\":[{\"name\": \"x\"}]" + "," + "\"id\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"version\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCdApplicationFlowDefinitionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.application(GitLabCdApplicationSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.definition());
        values.add(selector.definitionSteps(GitLabCdDefinitionStepSelector::name));
        values.add(selector.id());
        values.add(selector.updatedAt());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdApplicationFlowDefinitionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdApplicationFlowDefinitionSelectorImpl::new,
                GitLabCdApplicationFlowDefinitionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        List.of("x"),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1);
    }
}
