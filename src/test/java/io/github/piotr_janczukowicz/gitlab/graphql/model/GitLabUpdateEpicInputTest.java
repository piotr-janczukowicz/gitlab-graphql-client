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
class GitLabUpdateEpicInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIidIsNull() {
        final GitLabUpdateEpicInputBuilder builder = GitLabUpdateEpicInputBuilder.builder(
                        ModelCatalogFixtures.updateEpicInput())
                .iid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("iid");
    }

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabUpdateEpicInputBuilder builder = GitLabUpdateEpicInputBuilder.builder(
                        ModelCatalogFixtures.updateEpicInput())
                .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateEpicInput input =
                GitLabUpdateEpicInputBuilder.builder().iid("x").groupPath("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("iid", "x"), entry("groupPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateEpicInput input = GitLabUpdateEpicInputBuilder.builder()
                .clientMutationId("x")
                .iid("x")
                .groupPath("x")
                .title("x")
                .description("x")
                .confidential(true)
                .startDateFixed("x")
                .dueDateFixed("x")
                .startDateIsFixed(true)
                .dueDateIsFixed(true)
                .addLabelIds(List.of("x"))
                .removeLabelIds(List.of("x"))
                .addLabels(List.of("x"))
                .color("x")
                .stateEvent(GitLabEpicStateEvent.REOPEN)
                .removeLabels(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("iid", "x"),
                        entry("groupPath", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("confidential", true),
                        entry("startDateFixed", "x"),
                        entry("dueDateFixed", "x"),
                        entry("startDateIsFixed", true),
                        entry("dueDateIsFixed", true),
                        entry("addLabelIds", List.of("x")),
                        entry("removeLabelIds", List.of("x")),
                        entry("addLabels", List.of("x")),
                        entry("color", "x"),
                        entry("stateEvent", "REOPEN"),
                        entry("removeLabels", List.of("x")));
    }
}
