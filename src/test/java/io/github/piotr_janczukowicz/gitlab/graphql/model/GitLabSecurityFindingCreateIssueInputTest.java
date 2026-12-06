package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityFindingCreateIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUuidIsNull() {
        final GitLabSecurityFindingCreateIssueInputBuilder builder =
                GitLabSecurityFindingCreateIssueInputBuilder.builder(
                                ModelCatalogFixtures.securityFindingCreateIssueInput())
                        .uuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("uuid");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIsNull() {
        final GitLabSecurityFindingCreateIssueInputBuilder builder =
                GitLabSecurityFindingCreateIssueInputBuilder.builder(
                                ModelCatalogFixtures.securityFindingCreateIssueInput())
                        .project(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("project");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityFindingCreateIssueInput input = GitLabSecurityFindingCreateIssueInputBuilder.builder()
                .uuid("x")
                .project("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("uuid", "x"), entry("project", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityFindingCreateIssueInput input = GitLabSecurityFindingCreateIssueInputBuilder.builder()
                .clientMutationId("x")
                .uuid("x")
                .project("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("uuid", "x"), entry("project", "x"));
    }
}
