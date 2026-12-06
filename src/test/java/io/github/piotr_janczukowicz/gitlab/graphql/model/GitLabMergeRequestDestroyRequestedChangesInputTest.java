package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestDestroyRequestedChangesInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabMergeRequestDestroyRequestedChangesInputBuilder builder =
                GitLabMergeRequestDestroyRequestedChangesInputBuilder.builder(
                                ModelCatalogFixtures.mergeRequestDestroyRequestedChangesInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIidIsNull() {
        final GitLabMergeRequestDestroyRequestedChangesInputBuilder builder =
                GitLabMergeRequestDestroyRequestedChangesInputBuilder.builder(
                                ModelCatalogFixtures.mergeRequestDestroyRequestedChangesInput())
                        .iid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("iid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestDestroyRequestedChangesInput input =
                GitLabMergeRequestDestroyRequestedChangesInputBuilder.builder()
                        .projectPath("x")
                        .iid("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("iid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestDestroyRequestedChangesInput input =
                GitLabMergeRequestDestroyRequestedChangesInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .iid("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("projectPath", "x"), entry("iid", "x"));
    }
}
