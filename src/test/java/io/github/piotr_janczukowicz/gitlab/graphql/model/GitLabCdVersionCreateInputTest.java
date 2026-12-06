package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdVersionCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenArtifactSourceIdIsNull() {
        final GitLabCdVersionCreateInputBuilder builder = GitLabCdVersionCreateInputBuilder.builder(
                        ModelCatalogFixtures.cdVersionCreateInput())
                .artifactSourceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("artifactSourceId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabCdVersionCreateInputBuilder builder = GitLabCdVersionCreateInputBuilder.builder(
                        ModelCatalogFixtures.cdVersionCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdVersionCreateInput input = GitLabCdVersionCreateInputBuilder.builder()
                .artifactSourceId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("artifactSourceId", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdVersionCreateInput input = GitLabCdVersionCreateInputBuilder.builder()
                .clientMutationId("x")
                .artifactSourceId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("artifactSourceId", "x"), entry("name", "x"));
    }
}
