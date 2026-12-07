package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceSessionNegatedFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiGovernanceSessionNegatedFilterInput input =
                GitLabAiGovernanceSessionNegatedFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiGovernanceSessionNegatedFilterInput input =
                GitLabAiGovernanceSessionNegatedFilterInputBuilder.builder()
                        .flowType("x")
                        .projectPath("x")
                        .triggeredByUserId("x")
                        .triggerEventType(GitLabAiGovernanceSessionTriggerEventType.MENTION)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("flowType", "x"),
                        entry("projectPath", "x"),
                        entry("triggeredByUserId", "x"),
                        entry("triggerEventType", "MENTION"));
    }
}
