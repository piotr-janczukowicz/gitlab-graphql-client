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
class GitLabSetGroupSecretPushProtectionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSecretPushProtectionEnabledIsNull() {
        final GitLabSetGroupSecretPushProtectionInputBuilder builder =
                GitLabSetGroupSecretPushProtectionInputBuilder.builder(
                                ModelCatalogFixtures.setGroupSecretPushProtectionInput())
                        .secretPushProtectionEnabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("secretPushProtectionEnabled");
    }

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabSetGroupSecretPushProtectionInputBuilder builder =
                GitLabSetGroupSecretPushProtectionInputBuilder.builder(
                                ModelCatalogFixtures.setGroupSecretPushProtectionInput())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSetGroupSecretPushProtectionInput input = GitLabSetGroupSecretPushProtectionInputBuilder.builder()
                .secretPushProtectionEnabled(true)
                .namespacePath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("secretPushProtectionEnabled", true), entry("namespacePath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSetGroupSecretPushProtectionInput input = GitLabSetGroupSecretPushProtectionInputBuilder.builder()
                .clientMutationId("x")
                .secretPushProtectionEnabled(true)
                .namespacePath("x")
                .projectsToExclude(List.of(1))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("secretPushProtectionEnabled", true),
                        entry("namespacePath", "x"),
                        entry("projectsToExclude", List.of(1)));
    }
}
