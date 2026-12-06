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
class GitLabMergeRequestConflictFileResolutionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOurPathIsNull() {
        final GitLabMergeRequestConflictFileResolutionInputBuilder builder =
                GitLabMergeRequestConflictFileResolutionInputBuilder.builder(
                                ModelCatalogFixtures.mergeRequestConflictFileResolutionInput())
                        .ourPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ourPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenTheirPathIsNull() {
        final GitLabMergeRequestConflictFileResolutionInputBuilder builder =
                GitLabMergeRequestConflictFileResolutionInputBuilder.builder(
                                ModelCatalogFixtures.mergeRequestConflictFileResolutionInput())
                        .theirPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("theirPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestConflictFileResolutionInput input =
                GitLabMergeRequestConflictFileResolutionInputBuilder.builder()
                        .ourPath("x")
                        .theirPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ourPath", "x"), entry("theirPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestConflictFileResolutionInput input =
                GitLabMergeRequestConflictFileResolutionInputBuilder.builder()
                        .ourPath("x")
                        .theirPath("x")
                        .sections(List.of(GitLabMergeRequestConflictSectionResolutionInputBuilder.builder()
                                .sectionId("x")
                                .resolution(GitLabMergeRequestConflictSide.OURS)
                                .build()))
                        .content("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("ourPath", "x"),
                        entry("theirPath", "x"),
                        entry("sections", List.of(Map.ofEntries(entry("sectionId", "x"), entry("resolution", "OURS")))),
                        entry("content", "x"));
    }
}
