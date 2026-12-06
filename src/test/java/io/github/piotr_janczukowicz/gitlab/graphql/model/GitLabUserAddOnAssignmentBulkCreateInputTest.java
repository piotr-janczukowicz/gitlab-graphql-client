package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserAddOnAssignmentBulkCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAddOnPurchaseIdIsNull() {
        final GitLabUserAddOnAssignmentBulkCreateInputBuilder builder =
                GitLabUserAddOnAssignmentBulkCreateInputBuilder.builder(
                                ModelCatalogFixtures.userAddOnAssignmentBulkCreateInput())
                        .addOnPurchaseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("addOnPurchaseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIdsIsNull() {
        final GitLabUserAddOnAssignmentBulkCreateInputBuilder builder =
                GitLabUserAddOnAssignmentBulkCreateInputBuilder.builder(
                                ModelCatalogFixtures.userAddOnAssignmentBulkCreateInput())
                        .userIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUserAddOnAssignmentBulkCreateInput input = GitLabUserAddOnAssignmentBulkCreateInputBuilder.builder()
                .addOnPurchaseId("x")
                .userIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("addOnPurchaseId", "x"), entry("userIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUserAddOnAssignmentBulkCreateInput input = GitLabUserAddOnAssignmentBulkCreateInputBuilder.builder()
                .clientMutationId("x")
                .addOnPurchaseId("x")
                .userIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("addOnPurchaseId", "x"), entry("userIds", List.of("x")));
    }
}
