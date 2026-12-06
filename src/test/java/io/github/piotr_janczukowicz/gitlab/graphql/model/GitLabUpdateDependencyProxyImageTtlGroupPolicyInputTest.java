package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateDependencyProxyImageTtlGroupPolicyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder builder =
                GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder.builder(
                                ModelCatalogFixtures.updateDependencyProxyImageTtlGroupPolicyInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateDependencyProxyImageTtlGroupPolicyInput input =
                GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder.builder()
                        .groupPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateDependencyProxyImageTtlGroupPolicyInput input =
                GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder.builder()
                        .clientMutationId("x")
                        .groupPath("x")
                        .enabled(true)
                        .ttl(1)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("enabled", true),
                        entry("ttl", 1));
    }
}
