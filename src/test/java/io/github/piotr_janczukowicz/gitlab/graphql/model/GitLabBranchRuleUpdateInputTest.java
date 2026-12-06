package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchRuleUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabBranchRuleUpdateInputBuilder builder = GitLabBranchRuleUpdateInputBuilder.builder(
                        ModelCatalogFixtures.branchRuleUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabBranchRuleUpdateInputBuilder builder = GitLabBranchRuleUpdateInputBuilder.builder(
                        ModelCatalogFixtures.branchRuleUpdateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBranchRuleUpdateInput input =
                GitLabBranchRuleUpdateInputBuilder.builder().id("x").name("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBranchRuleUpdateInput input = GitLabBranchRuleUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .name("x")
                .branchProtection(GitLabBranchProtectionInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("branchProtection", Map.ofEntries()));
    }
}
