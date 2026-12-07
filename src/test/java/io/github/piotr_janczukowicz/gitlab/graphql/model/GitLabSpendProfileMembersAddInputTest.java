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
class GitLabSpendProfileMembersAddInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabSpendProfileMembersAddInputBuilder builder = GitLabSpendProfileMembersAddInputBuilder.builder(
                        ModelCatalogFixtures.spendProfileMembersAddInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIdsIsNull() {
        final GitLabSpendProfileMembersAddInputBuilder builder = GitLabSpendProfileMembersAddInputBuilder.builder(
                        ModelCatalogFixtures.spendProfileMembersAddInput())
                .userIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSpendProfileMembersAddInput input = GitLabSpendProfileMembersAddInputBuilder.builder()
                .id("x")
                .userIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("userIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSpendProfileMembersAddInput input = GitLabSpendProfileMembersAddInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .organizationId("x")
                .id("x")
                .userIds(List.of("x"))
                .moveFromOtherProfiles(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("organizationId", "x"),
                        entry("id", "x"),
                        entry("userIds", List.of("x")),
                        entry("moveFromOtherProfiles", true));
    }
}
