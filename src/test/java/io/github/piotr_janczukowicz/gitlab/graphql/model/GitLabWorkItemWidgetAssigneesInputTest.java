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
class GitLabWorkItemWidgetAssigneesInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAssigneeIdsIsNull() {
        final GitLabWorkItemWidgetAssigneesInputBuilder builder = GitLabWorkItemWidgetAssigneesInputBuilder.builder(
                        ModelCatalogFixtures.workItemWidgetAssigneesInput())
                .assigneeIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assigneeIds");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetAssigneesInput input = GitLabWorkItemWidgetAssigneesInputBuilder.builder()
                .assigneeIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("assigneeIds", List.of("x")));
    }
}
