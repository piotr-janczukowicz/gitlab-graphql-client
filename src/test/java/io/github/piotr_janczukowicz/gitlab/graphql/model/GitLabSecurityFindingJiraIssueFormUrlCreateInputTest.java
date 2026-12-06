package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityFindingJiraIssueFormUrlCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUuidIsNull() {
        final GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder builder =
                GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder.builder(
                                ModelCatalogFixtures.securityFindingJiraIssueFormUrlCreateInput())
                        .uuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("uuid");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIsNull() {
        final GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder builder =
                GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder.builder(
                                ModelCatalogFixtures.securityFindingJiraIssueFormUrlCreateInput())
                        .project(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("project");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityFindingJiraIssueFormUrlCreateInput input =
                GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder.builder()
                        .uuid("x")
                        .project("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("uuid", "x"), entry("project", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityFindingJiraIssueFormUrlCreateInput input =
                GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .uuid("x")
                        .project("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("uuid", "x"), entry("project", "x"));
    }
}
