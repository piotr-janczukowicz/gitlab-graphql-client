package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityFindingDismissInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUuidIsNull() {
        final GitLabSecurityFindingDismissInputBuilder builder = GitLabSecurityFindingDismissInputBuilder.builder(
                        ModelCatalogFixtures.securityFindingDismissInput())
                .uuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("uuid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityFindingDismissInput input =
                GitLabSecurityFindingDismissInputBuilder.builder().uuid("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("uuid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityFindingDismissInput input = GitLabSecurityFindingDismissInputBuilder.builder()
                .clientMutationId("x")
                .uuid("x")
                .comment("x")
                .dismissalReason(GitLabVulnerabilityDismissalReason.ACCEPTABLE_RISK)
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("uuid", "x"),
                        entry("comment", "x"),
                        entry("dismissalReason", "ACCEPTABLE_RISK"),
                        entry("projectPath", "x"));
    }
}
