package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserAddOnAssignmentCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAddOnPurchaseIdIsNull() {
        final GitLabUserAddOnAssignmentCreateInputBuilder builder = GitLabUserAddOnAssignmentCreateInputBuilder.builder(
                        ModelCatalogFixtures.userAddOnAssignmentCreateInput())
                .addOnPurchaseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("addOnPurchaseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIdIsNull() {
        final GitLabUserAddOnAssignmentCreateInputBuilder builder = GitLabUserAddOnAssignmentCreateInputBuilder.builder(
                        ModelCatalogFixtures.userAddOnAssignmentCreateInput())
                .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUserAddOnAssignmentCreateInput input = GitLabUserAddOnAssignmentCreateInputBuilder.builder()
                .addOnPurchaseId("x")
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("addOnPurchaseId", "x"), entry("userId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUserAddOnAssignmentCreateInput input = GitLabUserAddOnAssignmentCreateInputBuilder.builder()
                .clientMutationId("x")
                .addOnPurchaseId("x")
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("addOnPurchaseId", "x"), entry("userId", "x"));
    }
}
