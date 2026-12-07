package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSpendProfileDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabSpendProfileDeleteInputBuilder builder = GitLabSpendProfileDeleteInputBuilder.builder(
                        ModelCatalogFixtures.spendProfileDeleteInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSpendProfileDeleteInput input =
                GitLabSpendProfileDeleteInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSpendProfileDeleteInput input = GitLabSpendProfileDeleteInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .organizationId("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("organizationId", "x"),
                        entry("id", "x"));
    }
}
