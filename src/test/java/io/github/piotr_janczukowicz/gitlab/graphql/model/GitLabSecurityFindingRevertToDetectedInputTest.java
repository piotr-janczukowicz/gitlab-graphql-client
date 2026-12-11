package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityFindingRevertToDetectedInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUuidIsNull() {
        final GitLabSecurityFindingRevertToDetectedInputBuilder builder =
                GitLabSecurityFindingRevertToDetectedInputBuilder.builder(
                                ModelCatalogFixtures.securityFindingRevertToDetectedInput())
                        .uuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("uuid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityFindingRevertToDetectedInput input =
                GitLabSecurityFindingRevertToDetectedInputBuilder.builder()
                        .uuid("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("uuid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityFindingRevertToDetectedInput input =
                GitLabSecurityFindingRevertToDetectedInputBuilder.builder()
                        .clientMutationId("x")
                        .uuid("x")
                        .comment("x")
                        .projectPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("uuid", "x"),
                        entry("comment", "x"),
                        entry("projectPath", "x"));
    }
}
