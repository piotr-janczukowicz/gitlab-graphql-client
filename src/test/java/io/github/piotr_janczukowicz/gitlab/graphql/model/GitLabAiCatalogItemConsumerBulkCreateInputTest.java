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
class GitLabAiCatalogItemConsumerBulkCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenItemIdIsNull() {
        final GitLabAiCatalogItemConsumerBulkCreateInputBuilder builder =
                GitLabAiCatalogItemConsumerBulkCreateInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogItemConsumerBulkCreateInput())
                        .itemId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("itemId");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdsIsNull() {
        final GitLabAiCatalogItemConsumerBulkCreateInputBuilder builder =
                GitLabAiCatalogItemConsumerBulkCreateInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogItemConsumerBulkCreateInput())
                        .projectIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogItemConsumerBulkCreateInput input =
                GitLabAiCatalogItemConsumerBulkCreateInputBuilder.builder()
                        .itemId("x")
                        .projectIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("itemId", "x"), entry("projectIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogItemConsumerBulkCreateInput input =
                GitLabAiCatalogItemConsumerBulkCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .itemId("x")
                        .projectIds(List.of("x"))
                        .triggerTypes(List.of("x"))
                        .triggerFilter(GitLabJson.of("text"))
                        .triggerConditions(GitLabAiCatalogTriggerConditionsInputBuilder.builder()
                                .build())
                        .triggerGoals(GitLabJson.of("text"))
                        .pinnedVersion("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("itemId", "x"),
                        entry("projectIds", List.of("x")),
                        entry("triggerTypes", List.of("x")),
                        entry("triggerFilter", GitLabJson.of("text")),
                        entry("triggerConditions", Map.ofEntries()),
                        entry("triggerGoals", GitLabJson.of("text")),
                        entry("pinnedVersion", "x"));
    }
}
