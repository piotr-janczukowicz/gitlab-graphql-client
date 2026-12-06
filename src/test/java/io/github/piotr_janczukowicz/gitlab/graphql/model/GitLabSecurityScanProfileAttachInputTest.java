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
class GitLabSecurityScanProfileAttachInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSecurityScanProfileIdIsNull() {
        final GitLabSecurityScanProfileAttachInputBuilder builder = GitLabSecurityScanProfileAttachInputBuilder.builder(
                        ModelCatalogFixtures.securityScanProfileAttachInput())
                .securityScanProfileId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("securityScanProfileId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileAttachInput input = GitLabSecurityScanProfileAttachInputBuilder.builder()
                .securityScanProfileId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("securityScanProfileId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileAttachInput input = GitLabSecurityScanProfileAttachInputBuilder.builder()
                .clientMutationId("x")
                .securityScanProfileId("x")
                .projectIds(List.of("x"))
                .groupIds(List.of("x"))
                .mode(GitLabSecurityScanProfileAttachMode.SET)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("securityScanProfileId", "x"),
                        entry("projectIds", List.of("x")),
                        entry("groupIds", List.of("x")),
                        entry("mode", "SET"));
    }
}
