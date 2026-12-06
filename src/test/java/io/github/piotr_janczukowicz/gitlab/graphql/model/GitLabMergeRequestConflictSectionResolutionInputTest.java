package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestConflictSectionResolutionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSectionIdIsNull() {
        final GitLabMergeRequestConflictSectionResolutionInputBuilder builder =
                GitLabMergeRequestConflictSectionResolutionInputBuilder.builder(
                                ModelCatalogFixtures.mergeRequestConflictSectionResolutionInput())
                        .sectionId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sectionId");
    }

    @Test
    void constructor_shouldRefuseNull_whenResolutionIsNull() {
        final GitLabMergeRequestConflictSectionResolutionInputBuilder builder =
                GitLabMergeRequestConflictSectionResolutionInputBuilder.builder(
                                ModelCatalogFixtures.mergeRequestConflictSectionResolutionInput())
                        .resolution(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resolution");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestConflictSectionResolutionInput input =
                GitLabMergeRequestConflictSectionResolutionInputBuilder.builder()
                        .sectionId("x")
                        .resolution(GitLabMergeRequestConflictSide.OURS)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("sectionId", "x"), entry("resolution", "OURS"));
    }
}
