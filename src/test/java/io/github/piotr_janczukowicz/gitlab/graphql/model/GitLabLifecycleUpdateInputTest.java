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
class GitLabLifecycleUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabLifecycleUpdateInputBuilder builder = GitLabLifecycleUpdateInputBuilder.builder(
                        ModelCatalogFixtures.lifecycleUpdateInput())
                .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabLifecycleUpdateInputBuilder builder = GitLabLifecycleUpdateInputBuilder.builder(
                        ModelCatalogFixtures.lifecycleUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabLifecycleUpdateInput input = GitLabLifecycleUpdateInputBuilder.builder()
                .namespacePath("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabLifecycleUpdateInput input = GitLabLifecycleUpdateInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .id("x")
                .name("x")
                .statuses(List.of(GitLabWorkItemStatusInputBuilder.builder().build()))
                .defaultOpenStatusIndex(1)
                .defaultClosedStatusIndex(1)
                .defaultDuplicateStatusIndex(1)
                .statusMappings(List.of(GitLabStatusMappingInputBuilder.builder()
                        .oldStatusId("x")
                        .newStatusId("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("statuses", List.of(Map.ofEntries())),
                        entry("defaultOpenStatusIndex", 1),
                        entry("defaultClosedStatusIndex", 1),
                        entry("defaultDuplicateStatusIndex", 1),
                        entry(
                                "statusMappings",
                                List.of(Map.ofEntries(entry("oldStatusId", "x"), entry("newStatusId", "x")))));
    }
}
