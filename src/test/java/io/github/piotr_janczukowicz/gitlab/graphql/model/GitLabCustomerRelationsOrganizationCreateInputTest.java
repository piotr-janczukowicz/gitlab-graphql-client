package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomerRelationsOrganizationCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupIdIsNull() {
        final GitLabCustomerRelationsOrganizationCreateInputBuilder builder =
                GitLabCustomerRelationsOrganizationCreateInputBuilder.builder(
                                ModelCatalogFixtures.customerRelationsOrganizationCreateInput())
                        .groupId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabCustomerRelationsOrganizationCreateInputBuilder builder =
                GitLabCustomerRelationsOrganizationCreateInputBuilder.builder(
                                ModelCatalogFixtures.customerRelationsOrganizationCreateInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCustomerRelationsOrganizationCreateInput input =
                GitLabCustomerRelationsOrganizationCreateInputBuilder.builder()
                        .groupId("x")
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupId", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCustomerRelationsOrganizationCreateInput input =
                GitLabCustomerRelationsOrganizationCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .groupId("x")
                        .name("x")
                        .defaultRate(1.5)
                        .description("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupId", "x"),
                        entry("name", "x"),
                        entry("defaultRate", 1.5),
                        entry("description", "x"));
    }
}
