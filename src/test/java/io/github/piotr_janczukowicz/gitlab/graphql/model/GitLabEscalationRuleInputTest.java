package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEscalationRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenElapsedTimeSecondsIsNull() {
        final GitLabEscalationRuleInputBuilder builder = GitLabEscalationRuleInputBuilder.builder(
                        ModelCatalogFixtures.escalationRuleInput())
                .elapsedTimeSeconds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("elapsedTimeSeconds");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabEscalationRuleInputBuilder builder = GitLabEscalationRuleInputBuilder.builder(
                        ModelCatalogFixtures.escalationRuleInput())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEscalationRuleInput input = GitLabEscalationRuleInputBuilder.builder()
                .elapsedTimeSeconds(1)
                .status(GitLabEscalationRuleStatus.ACKNOWLEDGED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("elapsedTimeSeconds", 1), entry("status", "ACKNOWLEDGED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEscalationRuleInput input = GitLabEscalationRuleInputBuilder.builder()
                .oncallScheduleIid("x")
                .username("x")
                .elapsedTimeSeconds(1)
                .status(GitLabEscalationRuleStatus.ACKNOWLEDGED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("oncallScheduleIid", "x"),
                        entry("username", "x"),
                        entry("elapsedTimeSeconds", 1),
                        entry("status", "ACKNOWLEDGED"));
    }
}
