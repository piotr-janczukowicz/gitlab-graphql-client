package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelBoundaryBlockedModelInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBaseModelIsNull() {
        final GitLabAiModelBoundaryBlockedModelInputBuilder builder =
                GitLabAiModelBoundaryBlockedModelInputBuilder.builder(
                                ModelCatalogFixtures.aiModelBoundaryBlockedModelInput())
                        .baseModel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("baseModel");
    }

    @Test
    void constructor_shouldRefuseNull_whenReasonIsNull() {
        final GitLabAiModelBoundaryBlockedModelInputBuilder builder =
                GitLabAiModelBoundaryBlockedModelInputBuilder.builder(
                                ModelCatalogFixtures.aiModelBoundaryBlockedModelInput())
                        .reason(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reason");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiModelBoundaryBlockedModelInput input = GitLabAiModelBoundaryBlockedModelInputBuilder.builder()
                .baseModel("x")
                .reason(GitLabAiModelBoundaryBlockReason.COST)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("baseModel", "x"), entry("reason", "COST"));
    }
}
