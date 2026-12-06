package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchRuleSquashOptionUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchRuleIdIsNull() {
        final GitLabBranchRuleSquashOptionUpdateInputBuilder builder =
                GitLabBranchRuleSquashOptionUpdateInputBuilder.builder(
                                ModelCatalogFixtures.branchRuleSquashOptionUpdateInput())
                        .branchRuleId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branchRuleId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSquashOptionIsNull() {
        final GitLabBranchRuleSquashOptionUpdateInputBuilder builder =
                GitLabBranchRuleSquashOptionUpdateInputBuilder.builder(
                                ModelCatalogFixtures.branchRuleSquashOptionUpdateInput())
                        .squashOption(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("squashOption");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBranchRuleSquashOptionUpdateInput input = GitLabBranchRuleSquashOptionUpdateInputBuilder.builder()
                .branchRuleId("x")
                .squashOption(GitLabSquashOptionSetting.NEVER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("branchRuleId", "x"), entry("squashOption", "NEVER"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBranchRuleSquashOptionUpdateInput input = GitLabBranchRuleSquashOptionUpdateInputBuilder.builder()
                .clientMutationId("x")
                .branchRuleId("x")
                .squashOption(GitLabSquashOptionSetting.NEVER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("branchRuleId", "x"), entry("squashOption", "NEVER"));
    }
}
