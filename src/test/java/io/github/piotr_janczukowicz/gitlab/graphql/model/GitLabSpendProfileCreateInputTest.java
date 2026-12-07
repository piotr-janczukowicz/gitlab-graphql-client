package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSpendProfileCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabSpendProfileCreateInputBuilder builder = GitLabSpendProfileCreateInputBuilder.builder(
                        ModelCatalogFixtures.spendProfileCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenSharedCapEnabledIsNull() {
        final GitLabSpendProfileCreateInputBuilder builder = GitLabSpendProfileCreateInputBuilder.builder(
                        ModelCatalogFixtures.spendProfileCreateInput())
                .sharedCapEnabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sharedCapEnabled");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSpendProfileCreateInput input = GitLabSpendProfileCreateInputBuilder.builder()
                .name("x")
                .sharedCapEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("sharedCapEnabled", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSpendProfileCreateInput input = GitLabSpendProfileCreateInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .organizationId("x")
                .name("x")
                .sharedCap(1.5)
                .sharedCapEnabled(true)
                .isDefault(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("organizationId", "x"),
                        entry("name", "x"),
                        entry("sharedCap", 1.5),
                        entry("sharedCapEnabled", true),
                        entry("isDefault", true));
    }
}
