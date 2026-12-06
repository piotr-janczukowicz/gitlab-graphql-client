package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIssuableResourceLinkCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabIssuableResourceLinkCreateInputBuilder builder =
                GitLabIssuableResourceLinkCreateInputBuilder.builder(
                                ModelCatalogFixtures.issuableResourceLinkCreateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenLinkIsNull() {
        final GitLabIssuableResourceLinkCreateInputBuilder builder =
                GitLabIssuableResourceLinkCreateInputBuilder.builder(
                                ModelCatalogFixtures.issuableResourceLinkCreateInput())
                        .link(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("link");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabIssuableResourceLinkCreateInput input = GitLabIssuableResourceLinkCreateInputBuilder.builder()
                .id("x")
                .link("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("link", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabIssuableResourceLinkCreateInput input = GitLabIssuableResourceLinkCreateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .link("x")
                .linkText("x")
                .linkType(GitLabIssuableResourceLinkType.GENERAL)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("link", "x"),
                        entry("linkText", "x"),
                        entry("linkType", "general"));
    }
}
