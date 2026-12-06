package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdArtifactSourceInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabCdArtifactSourceInputBuilder builder = GitLabCdArtifactSourceInputBuilder.builder(
                        ModelCatalogFixtures.cdArtifactSourceInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenSourceRefIsNull() {
        final GitLabCdArtifactSourceInputBuilder builder = GitLabCdArtifactSourceInputBuilder.builder(
                        ModelCatalogFixtures.cdArtifactSourceInput())
                .sourceRef(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sourceRef");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdArtifactSourceInput input = GitLabCdArtifactSourceInputBuilder.builder()
                .name("x")
                .sourceRef("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("sourceRef", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdArtifactSourceInput input = GitLabCdArtifactSourceInputBuilder.builder()
                .name("x")
                .sourceRef("x")
                .sourceConfig(GitLabJson.of("text"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"), entry("sourceRef", "x"), entry("sourceConfig", GitLabJson.of("text")));
    }
}
