package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestSetMilestoneInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabMergeRequestSetMilestoneInputBuilder builder = GitLabMergeRequestSetMilestoneInputBuilder.builder(
                        ModelCatalogFixtures.mergeRequestSetMilestoneInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIidIsNull() {
        final GitLabMergeRequestSetMilestoneInputBuilder builder = GitLabMergeRequestSetMilestoneInputBuilder.builder(
                        ModelCatalogFixtures.mergeRequestSetMilestoneInput())
                .iid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("iid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestSetMilestoneInput input = GitLabMergeRequestSetMilestoneInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("iid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestSetMilestoneInput input = GitLabMergeRequestSetMilestoneInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .milestoneId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("milestoneId", "x"));
    }
}
