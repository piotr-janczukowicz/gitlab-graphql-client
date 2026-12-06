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
class GitLabGeoRegistriesBulkUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRegistryClassIsNull() {
        final GitLabGeoRegistriesBulkUpdateInputBuilder builder = GitLabGeoRegistriesBulkUpdateInputBuilder.builder(
                        ModelCatalogFixtures.geoRegistriesBulkUpdateInput())
                .registryClass(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("registryClass");
    }

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabGeoRegistriesBulkUpdateInputBuilder builder = GitLabGeoRegistriesBulkUpdateInputBuilder.builder(
                        ModelCatalogFixtures.geoRegistriesBulkUpdateInput())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGeoRegistriesBulkUpdateInput input = GitLabGeoRegistriesBulkUpdateInputBuilder.builder()
                .registryClass(GitLabGeoRegistryClass.ABUSE_REPORT_UPLOAD_REGISTRY)
                .action(GitLabGeoRegistriesBulkAction.REVERIFY_ALL)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("registryClass", "ABUSE_REPORT_UPLOAD_REGISTRY"), entry("action", "REVERIFY_ALL"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGeoRegistriesBulkUpdateInput input = GitLabGeoRegistriesBulkUpdateInputBuilder.builder()
                .clientMutationId("x")
                .registryClass(GitLabGeoRegistryClass.ABUSE_REPORT_UPLOAD_REGISTRY)
                .action(GitLabGeoRegistriesBulkAction.REVERIFY_ALL)
                .ids(List.of("x"))
                .replicationState(GitLabReplicationStateEnum.PENDING)
                .verificationState(GitLabVerificationStateEnum.PENDING)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("registryClass", "ABUSE_REPORT_UPLOAD_REGISTRY"),
                        entry("action", "REVERIFY_ALL"),
                        entry("ids", List.of("x")),
                        entry("replicationState", "PENDING"),
                        entry("verificationState", "PENDING"));
    }
}
