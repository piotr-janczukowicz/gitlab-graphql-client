package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApproveDeploymentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabApproveDeploymentInputBuilder builder = GitLabApproveDeploymentInputBuilder.builder(
                        ModelCatalogFixtures.approveDeploymentInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabApproveDeploymentInputBuilder builder = GitLabApproveDeploymentInputBuilder.builder(
                        ModelCatalogFixtures.approveDeploymentInput())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabApproveDeploymentInput input = GitLabApproveDeploymentInputBuilder.builder()
                .id("x")
                .status(GitLabDeploymentsApprovalStatus.APPROVED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("status", "APPROVED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabApproveDeploymentInput input = GitLabApproveDeploymentInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .status(GitLabDeploymentsApprovalStatus.APPROVED)
                .comment("x")
                .representedAs("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("status", "APPROVED"),
                        entry("comment", "x"),
                        entry("representedAs", "x"));
    }
}
