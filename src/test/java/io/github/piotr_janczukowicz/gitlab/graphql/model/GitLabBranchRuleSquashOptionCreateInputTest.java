package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchRuleSquashOptionCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchRuleIdIsNull() {
        final GitLabBranchRuleSquashOptionCreateInputBuilder builder =
                GitLabBranchRuleSquashOptionCreateInputBuilder.builder(
                                ModelCatalogFixtures.branchRuleSquashOptionCreateInput())
                        .branchRuleId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branchRuleId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSquashOptionIsNull() {
        final GitLabBranchRuleSquashOptionCreateInputBuilder builder =
                GitLabBranchRuleSquashOptionCreateInputBuilder.builder(
                                ModelCatalogFixtures.branchRuleSquashOptionCreateInput())
                        .squashOption(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("squashOption");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBranchRuleSquashOptionCreateInput input = GitLabBranchRuleSquashOptionCreateInputBuilder.builder()
                .branchRuleId("x")
                .squashOption(GitLabSquashOptionSetting.NEVER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("branchRuleId", "x"), entry("squashOption", "NEVER"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBranchRuleSquashOptionCreateInput input = GitLabBranchRuleSquashOptionCreateInputBuilder.builder()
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
