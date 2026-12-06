package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCorpusCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPackageIdIsNull() {
        final GitLabCorpusCreateInputBuilder builder = GitLabCorpusCreateInputBuilder.builder(
                        ModelCatalogFixtures.corpusCreateInput())
                .packageId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packageId");
    }

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabCorpusCreateInputBuilder builder = GitLabCorpusCreateInputBuilder.builder(
                        ModelCatalogFixtures.corpusCreateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCorpusCreateInput input = GitLabCorpusCreateInputBuilder.builder()
                .packageId("x")
                .fullPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("packageId", "x"), entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCorpusCreateInput input = GitLabCorpusCreateInputBuilder.builder()
                .clientMutationId("x")
                .packageId("x")
                .fullPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("packageId", "x"), entry("fullPath", "x"));
    }
}
