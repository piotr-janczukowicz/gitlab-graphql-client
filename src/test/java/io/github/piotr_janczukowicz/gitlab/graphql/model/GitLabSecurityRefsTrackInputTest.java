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
class GitLabSecurityRefsTrackInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabSecurityRefsTrackInputBuilder builder = GitLabSecurityRefsTrackInputBuilder.builder(
                        ModelCatalogFixtures.securityRefsTrackInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenRefsIsNull() {
        final GitLabSecurityRefsTrackInputBuilder builder = GitLabSecurityRefsTrackInputBuilder.builder(
                        ModelCatalogFixtures.securityRefsTrackInput())
                .refs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("refs");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityRefsTrackInput input = GitLabSecurityRefsTrackInputBuilder.builder()
                .projectPath("x")
                .refs(List.of(GitLabSecurityRefInputBuilder.builder()
                        .name("x")
                        .refType(GitLabSecurityTrackedRefType.BRANCH)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("refs", List.of(Map.ofEntries(entry("name", "x"), entry("refType", "BRANCH")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityRefsTrackInput input = GitLabSecurityRefsTrackInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .refs(List.of(GitLabSecurityRefInputBuilder.builder()
                        .name("x")
                        .refType(GitLabSecurityTrackedRefType.BRANCH)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("refs", List.of(Map.ofEntries(entry("name", "x"), entry("refType", "BRANCH")))));
    }
}
