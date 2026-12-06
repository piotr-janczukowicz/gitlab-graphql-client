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
class GitLabAiFeatureSettingUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFeaturesIsNull() {
        final GitLabAiFeatureSettingUpdateInputBuilder builder = GitLabAiFeatureSettingUpdateInputBuilder.builder(
                        ModelCatalogFixtures.aiFeatureSettingUpdateInput())
                .features(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("features");
    }

    @Test
    void constructor_shouldRefuseNull_whenProviderIsNull() {
        final GitLabAiFeatureSettingUpdateInputBuilder builder = GitLabAiFeatureSettingUpdateInputBuilder.builder(
                        ModelCatalogFixtures.aiFeatureSettingUpdateInput())
                .provider(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("provider");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiFeatureSettingUpdateInput input = GitLabAiFeatureSettingUpdateInputBuilder.builder()
                .features(List.of(GitLabAiFeatures.CODE_GENERATIONS))
                .provider(GitLabAiFeatureProviders.DISABLED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("features", List.of("CODE_GENERATIONS")), entry("provider", "DISABLED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiFeatureSettingUpdateInput input = GitLabAiFeatureSettingUpdateInputBuilder.builder()
                .clientMutationId("x")
                .features(List.of(GitLabAiFeatures.CODE_GENERATIONS))
                .provider(GitLabAiFeatureProviders.DISABLED)
                .aiSelfHostedModelId("x")
                .offeredModelRef("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("features", List.of("CODE_GENERATIONS")),
                        entry("provider", "DISABLED"),
                        entry("aiSelfHostedModelId", "x"),
                        entry("offeredModelRef", "x"));
    }
}
