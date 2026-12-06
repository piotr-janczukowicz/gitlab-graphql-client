package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityAiFlowFeedbackCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenVulnerabilityIdIsNull() {
        final GitLabSecurityAiFlowFeedbackCreateInputBuilder builder =
                GitLabSecurityAiFlowFeedbackCreateInputBuilder.builder(
                                ModelCatalogFixtures.securityAiFlowFeedbackCreateInput())
                        .vulnerabilityId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("vulnerabilityId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSentimentIsNull() {
        final GitLabSecurityAiFlowFeedbackCreateInputBuilder builder =
                GitLabSecurityAiFlowFeedbackCreateInputBuilder.builder(
                                ModelCatalogFixtures.securityAiFlowFeedbackCreateInput())
                        .sentiment(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sentiment");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityAiFlowFeedbackCreateInput input = GitLabSecurityAiFlowFeedbackCreateInputBuilder.builder()
                .vulnerabilityId("x")
                .sentiment(GitLabSecurityAiFlowFeedbackSentiment.AGREE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("vulnerabilityId", "x"), entry("sentiment", "AGREE"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityAiFlowFeedbackCreateInput input = GitLabSecurityAiFlowFeedbackCreateInputBuilder.builder()
                .clientMutationId("x")
                .vulnerabilityId("x")
                .sentiment(GitLabSecurityAiFlowFeedbackSentiment.AGREE)
                .reasons(List.of(GitLabSecurityAiFlowFeedbackReason.VERDICT_WRONG))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("vulnerabilityId", "x"),
                        entry("sentiment", "AGREE"),
                        entry("reasons", List.of("VERDICT_WRONG")));
    }
}
