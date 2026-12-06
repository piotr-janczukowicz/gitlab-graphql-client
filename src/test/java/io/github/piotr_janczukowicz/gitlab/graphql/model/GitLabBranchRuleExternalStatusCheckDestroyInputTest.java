package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchRuleExternalStatusCheckDestroyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabBranchRuleExternalStatusCheckDestroyInputBuilder builder =
                GitLabBranchRuleExternalStatusCheckDestroyInputBuilder.builder(
                                ModelCatalogFixtures.branchRuleExternalStatusCheckDestroyInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenBranchRuleIdIsNull() {
        final GitLabBranchRuleExternalStatusCheckDestroyInputBuilder builder =
                GitLabBranchRuleExternalStatusCheckDestroyInputBuilder.builder(
                                ModelCatalogFixtures.branchRuleExternalStatusCheckDestroyInput())
                        .branchRuleId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branchRuleId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBranchRuleExternalStatusCheckDestroyInput input =
                GitLabBranchRuleExternalStatusCheckDestroyInputBuilder.builder()
                        .id("x")
                        .branchRuleId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("branchRuleId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBranchRuleExternalStatusCheckDestroyInput input =
                GitLabBranchRuleExternalStatusCheckDestroyInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .branchRuleId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("branchRuleId", "x"));
    }
}
