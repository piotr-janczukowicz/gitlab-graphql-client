package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchRuleSquashOptionDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchRuleIdIsNull() {
        final GitLabBranchRuleSquashOptionDeleteInputBuilder builder =
                GitLabBranchRuleSquashOptionDeleteInputBuilder.builder(
                                ModelCatalogFixtures.branchRuleSquashOptionDeleteInput())
                        .branchRuleId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branchRuleId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBranchRuleSquashOptionDeleteInput input = GitLabBranchRuleSquashOptionDeleteInputBuilder.builder()
                .branchRuleId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("branchRuleId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBranchRuleSquashOptionDeleteInput input = GitLabBranchRuleSquashOptionDeleteInputBuilder.builder()
                .clientMutationId("x")
                .branchRuleId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("branchRuleId", "x"));
    }
}
