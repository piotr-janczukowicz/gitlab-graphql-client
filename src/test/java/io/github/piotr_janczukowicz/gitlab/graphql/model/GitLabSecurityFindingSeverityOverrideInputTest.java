package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityFindingSeverityOverrideInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUuidIsNull() {
        final GitLabSecurityFindingSeverityOverrideInputBuilder builder =
                GitLabSecurityFindingSeverityOverrideInputBuilder.builder(
                                ModelCatalogFixtures.securityFindingSeverityOverrideInput())
                        .uuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("uuid");
    }

    @Test
    void constructor_shouldRefuseNull_whenSeverityIsNull() {
        final GitLabSecurityFindingSeverityOverrideInputBuilder builder =
                GitLabSecurityFindingSeverityOverrideInputBuilder.builder(
                                ModelCatalogFixtures.securityFindingSeverityOverrideInput())
                        .severity(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("severity");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityFindingSeverityOverrideInput input =
                GitLabSecurityFindingSeverityOverrideInputBuilder.builder()
                        .uuid("x")
                        .severity(GitLabVulnerabilitySeverity.INFO)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("uuid", "x"), entry("severity", "INFO"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityFindingSeverityOverrideInput input =
                GitLabSecurityFindingSeverityOverrideInputBuilder.builder()
                        .clientMutationId("x")
                        .uuid("x")
                        .severity(GitLabVulnerabilitySeverity.INFO)
                        .projectPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("uuid", "x"),
                        entry("severity", "INFO"),
                        entry("projectPath", "x"));
    }
}
