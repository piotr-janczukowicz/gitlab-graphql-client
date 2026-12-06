package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabSecurityFindingExternalIssueLinkCreateInputTest {

    private static GitLabSecurityFindingExternalIssueLinkCreateInputBuilder valid() {
        return GitLabSecurityFindingExternalIssueLinkCreateInputBuilder.builder(
                ModelCatalogFixtures.securityFindingExternalIssueLinkCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("uuid", valid().uuid(null)),
                Arguments.of("linkType", valid().linkType(null)),
                Arguments.of("project", valid().project(null)),
                Arguments.of("externalTracker", valid().externalTracker(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabSecurityFindingExternalIssueLinkCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityFindingExternalIssueLinkCreateInput input =
                GitLabSecurityFindingExternalIssueLinkCreateInputBuilder.builder()
                        .uuid("x")
                        .linkType(GitLabVulnerabilityExternalIssueLinkType.CREATED)
                        .project("x")
                        .externalTracker(GitLabVulnerabilityExternalIssueLinkExternalTracker.JIRA)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("uuid", "x"),
                        entry("linkType", "CREATED"),
                        entry("project", "x"),
                        entry("externalTracker", "JIRA"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityFindingExternalIssueLinkCreateInput input =
                GitLabSecurityFindingExternalIssueLinkCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .uuid("x")
                        .linkType(GitLabVulnerabilityExternalIssueLinkType.CREATED)
                        .project("x")
                        .externalTracker(GitLabVulnerabilityExternalIssueLinkExternalTracker.JIRA)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("uuid", "x"),
                        entry("linkType", "CREATED"),
                        entry("project", "x"),
                        entry("externalTracker", "JIRA"));
    }
}
