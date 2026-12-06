package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProcessUserBillablePromotionRequestInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUserIdIsNull() {
        final GitLabProcessUserBillablePromotionRequestInputBuilder builder =
                GitLabProcessUserBillablePromotionRequestInputBuilder.builder(
                                ModelCatalogFixtures.processUserBillablePromotionRequestInput())
                        .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userId");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabProcessUserBillablePromotionRequestInputBuilder builder =
                GitLabProcessUserBillablePromotionRequestInputBuilder.builder(
                                ModelCatalogFixtures.processUserBillablePromotionRequestInput())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProcessUserBillablePromotionRequestInput input =
                GitLabProcessUserBillablePromotionRequestInputBuilder.builder()
                        .userId("x")
                        .status(GitLabMemberApprovalStatusType.APPROVED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("userId", "x"), entry("status", "APPROVED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProcessUserBillablePromotionRequestInput input =
                GitLabProcessUserBillablePromotionRequestInputBuilder.builder()
                        .clientMutationId("x")
                        .userId("x")
                        .status(GitLabMemberApprovalStatusType.APPROVED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("userId", "x"), entry("status", "APPROVED"));
    }
}
