package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowToolCallGovernanceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"governingContainerPath\":\"x\"" + "," + "\"message\":\"x\"" + ","
            + "\"permission\":\"ALLOW\"" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowToolCallGovernanceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.governingContainerPath());
        values.add(selector.message());
        values.add(selector.permission());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowToolCallGovernanceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowToolCallGovernanceSelectorImpl::new,
                GitLabDuoWorkflowToolCallGovernanceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", GitLabAiToolPermission.ALLOW);
    }
}
