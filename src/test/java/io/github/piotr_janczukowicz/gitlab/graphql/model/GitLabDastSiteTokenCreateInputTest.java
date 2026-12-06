package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastSiteTokenCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabDastSiteTokenCreateInputBuilder builder = GitLabDastSiteTokenCreateInputBuilder.builder(
                        ModelCatalogFixtures.dastSiteTokenCreateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastSiteTokenCreateInput input =
                GitLabDastSiteTokenCreateInputBuilder.builder().fullPath("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastSiteTokenCreateInput input = GitLabDastSiteTokenCreateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .targetUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("fullPath", "x"), entry("targetUrl", "x"));
    }
}
