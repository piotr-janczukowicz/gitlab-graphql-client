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
class GitLabAiCatalogItemConsumerCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenItemIdIsNull() {
        final GitLabAiCatalogItemConsumerCreateInputBuilder builder =
                GitLabAiCatalogItemConsumerCreateInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogItemConsumerCreateInput())
                        .itemId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("itemId");
    }

    @Test
    void constructor_shouldRefuseNull_whenTargetIsNull() {
        final GitLabAiCatalogItemConsumerCreateInputBuilder builder =
                GitLabAiCatalogItemConsumerCreateInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogItemConsumerCreateInput())
                        .target(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("target");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogItemConsumerCreateInput input = GitLabAiCatalogItemConsumerCreateInputBuilder.builder()
                .itemId("x")
                .target(GitLabItemConsumerTargetInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("itemId", "x"), entry("target", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogItemConsumerCreateInput input = GitLabAiCatalogItemConsumerCreateInputBuilder.builder()
                .clientMutationId("x")
                .itemId("x")
                .target(GitLabItemConsumerTargetInputBuilder.builder().build())
                .triggerTypes(List.of("x"))
                .triggerFilter(GitLabJson.of("text"))
                .triggerConditions(
                        GitLabAiCatalogTriggerConditionsInputBuilder.builder().build())
                .triggerGoals(GitLabJson.of("text"))
                .parentItemConsumerId("x")
                .consumerKind(GitLabAiCatalogItemConsumerKind.DIRECT)
                .replaceExistingDirectConfigurations(true)
                .pinnedVersion("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("itemId", "x"),
                        entry("target", Map.ofEntries()),
                        entry("triggerTypes", List.of("x")),
                        entry("triggerFilter", GitLabJson.of("text")),
                        entry("triggerConditions", Map.ofEntries()),
                        entry("triggerGoals", GitLabJson.of("text")),
                        entry("parentItemConsumerId", "x"),
                        entry("consumerKind", "DIRECT"),
                        entry("replaceExistingDirectConfigurations", true),
                        entry("pinnedVersion", "x"));
    }
}
