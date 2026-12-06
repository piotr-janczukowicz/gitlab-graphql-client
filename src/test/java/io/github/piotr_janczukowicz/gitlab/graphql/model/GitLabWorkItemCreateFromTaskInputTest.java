package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemCreateFromTaskInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemCreateFromTaskInputBuilder builder = GitLabWorkItemCreateFromTaskInputBuilder.builder(
                        ModelCatalogFixtures.workItemCreateFromTaskInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenWorkItemDataIsNull() {
        final GitLabWorkItemCreateFromTaskInputBuilder builder = GitLabWorkItemCreateFromTaskInputBuilder.builder(
                        ModelCatalogFixtures.workItemCreateFromTaskInput())
                .workItemData(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workItemData");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemCreateFromTaskInput input = GitLabWorkItemCreateFromTaskInputBuilder.builder()
                .id("x")
                .workItemData(GitLabWorkItemConvertTaskInputBuilder.builder()
                        .lineNumberEnd(1)
                        .lineNumberStart(1)
                        .lockVersion(1)
                        .title("x")
                        .workItemTypeId("x")
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("id", "x"),
                        entry(
                                "workItemData",
                                Map.ofEntries(
                                        entry("lineNumberEnd", 1),
                                        entry("lineNumberStart", 1),
                                        entry("lockVersion", 1),
                                        entry("title", "x"),
                                        entry("workItemTypeId", "x"))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemCreateFromTaskInput input = GitLabWorkItemCreateFromTaskInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .workItemData(GitLabWorkItemConvertTaskInputBuilder.builder()
                        .lineNumberEnd(1)
                        .lineNumberStart(1)
                        .lockVersion(1)
                        .title("x")
                        .workItemTypeId("x")
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry(
                                "workItemData",
                                Map.ofEntries(
                                        entry("lineNumberEnd", 1),
                                        entry("lineNumberStart", 1),
                                        entry("lockVersion", 1),
                                        entry("title", "x"),
                                        entry("workItemTypeId", "x"))));
    }
}
