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
class GitLabWorkItemBulkUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdsIsNull() {
        final GitLabWorkItemBulkUpdateInputBuilder builder = GitLabWorkItemBulkUpdateInputBuilder.builder(
                        ModelCatalogFixtures.workItemBulkUpdateInput())
                .ids(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ids");
    }

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabWorkItemBulkUpdateInputBuilder builder = GitLabWorkItemBulkUpdateInputBuilder.builder(
                        ModelCatalogFixtures.workItemBulkUpdateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemBulkUpdateInput input = GitLabWorkItemBulkUpdateInputBuilder.builder()
                .ids(List.of("x"))
                .fullPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ids", List.of("x")), entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemBulkUpdateInput input = GitLabWorkItemBulkUpdateInputBuilder.builder()
                .clientMutationId("x")
                .assigneesWidget(GitLabWorkItemWidgetAssigneesInputBuilder.builder()
                        .assigneeIds(List.of("x"))
                        .build())
                .confidential(true)
                .ids(List.of("x"))
                .milestoneWidget(
                        GitLabWorkItemWidgetMilestoneInputBuilder.builder().build())
                .stateEvent(GitLabWorkItemStateEvent.REOPEN)
                .subscriptionEvent(GitLabWorkItemSubscriptionEvent.SUBSCRIBE)
                .fullPath("x")
                .labelsWidget(
                        GitLabWorkItemWidgetLabelsUpdateInputBuilder.builder().build())
                .hierarchyWidget(GitLabWorkItemWidgetHierarchyCreateInputBuilder.builder()
                        .build())
                .healthStatusWidget(
                        GitLabWorkItemWidgetHealthStatusInputBuilder.builder().build())
                .iterationWidget(
                        GitLabWorkItemWidgetIterationInputBuilder.builder().build())
                .statusWidget(GitLabWorkItemWidgetStatusInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("assigneesWidget", Map.ofEntries(entry("assigneeIds", List.of("x")))),
                        entry("confidential", true),
                        entry("ids", List.of("x")),
                        entry("milestoneWidget", Map.ofEntries()),
                        entry("stateEvent", "REOPEN"),
                        entry("subscriptionEvent", "SUBSCRIBE"),
                        entry("fullPath", "x"),
                        entry("labelsWidget", Map.ofEntries()),
                        entry("hierarchyWidget", Map.ofEntries()),
                        entry("healthStatusWidget", Map.ofEntries()),
                        entry("iterationWidget", Map.ofEntries()),
                        entry("statusWidget", Map.ofEntries()));
    }
}
