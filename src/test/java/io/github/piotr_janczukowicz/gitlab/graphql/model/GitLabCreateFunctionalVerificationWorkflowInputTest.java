package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateFunctionalVerificationWorkflowInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCheckTypeIsNull() {
        final GitLabCreateFunctionalVerificationWorkflowInputBuilder builder =
                GitLabCreateFunctionalVerificationWorkflowInputBuilder.builder(
                                ModelCatalogFixtures.createFunctionalVerificationWorkflowInput())
                        .checkType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("checkType");
    }

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabCreateFunctionalVerificationWorkflowInputBuilder builder =
                GitLabCreateFunctionalVerificationWorkflowInputBuilder.builder(
                                ModelCatalogFixtures.createFunctionalVerificationWorkflowInput())
                        .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateFunctionalVerificationWorkflowInput input =
                GitLabCreateFunctionalVerificationWorkflowInputBuilder.builder()
                        .checkType(GitLabFunctionalVerificationCheckType.AGENTIC_CHAT)
                        .fullPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("checkType", "AGENTIC_CHAT"), entry("fullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateFunctionalVerificationWorkflowInput input =
                GitLabCreateFunctionalVerificationWorkflowInputBuilder.builder()
                        .clientMutationId("x")
                        .checkType(GitLabFunctionalVerificationCheckType.AGENTIC_CHAT)
                        .fullPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("checkType", "AGENTIC_CHAT"), entry("fullPath", "x"));
    }
}
