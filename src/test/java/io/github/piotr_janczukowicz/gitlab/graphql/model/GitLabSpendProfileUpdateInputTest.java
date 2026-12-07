package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSpendProfileUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabSpendProfileUpdateInputBuilder builder = GitLabSpendProfileUpdateInputBuilder.builder(
                        ModelCatalogFixtures.spendProfileUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSpendProfileUpdateInput input =
                GitLabSpendProfileUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSpendProfileUpdateInput input = GitLabSpendProfileUpdateInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .organizationId("x")
                .id("x")
                .name("x")
                .sharedCap(OptionalNull.of(1.5))
                .sharedCapEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("organizationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("sharedCap", 1.5),
                        entry("sharedCapEnabled", true));
    }

    @Test
    void toVariable_shouldSendNull_whenSharedCapIsExplicitlyNull() {
        final GitLabSpendProfileUpdateInput input = GitLabSpendProfileUpdateInputBuilder.builder()
                .id("x")
                .sharedCap(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("sharedCap", null);
    }
}
