package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomerRelationsContactUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabCustomerRelationsContactUpdateInputBuilder builder =
                GitLabCustomerRelationsContactUpdateInputBuilder.builder(
                                ModelCatalogFixtures.customerRelationsContactUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCustomerRelationsContactUpdateInput input =
                GitLabCustomerRelationsContactUpdateInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCustomerRelationsContactUpdateInput input =
                GitLabCustomerRelationsContactUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .organizationId("x")
                        .firstName("x")
                        .lastName("x")
                        .phone("x")
                        .email("x")
                        .description("x")
                        .active(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("organizationId", "x"),
                        entry("firstName", "x"),
                        entry("lastName", "x"),
                        entry("phone", "x"),
                        entry("email", "x"),
                        entry("description", "x"),
                        entry("active", true));
    }
}
