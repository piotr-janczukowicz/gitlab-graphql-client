package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomerRelationsOrganizationUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabCustomerRelationsOrganizationUpdateInputBuilder builder =
                GitLabCustomerRelationsOrganizationUpdateInputBuilder.builder(
                                ModelCatalogFixtures.customerRelationsOrganizationUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCustomerRelationsOrganizationUpdateInput input =
                GitLabCustomerRelationsOrganizationUpdateInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCustomerRelationsOrganizationUpdateInput input =
                GitLabCustomerRelationsOrganizationUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .name("x")
                        .defaultRate(1.5)
                        .description("x")
                        .active(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("defaultRate", 1.5),
                        entry("description", "x"),
                        entry("active", true));
    }
}
