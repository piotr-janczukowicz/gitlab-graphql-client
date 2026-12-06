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
class GitLabWorkItemWidgetCrmContactsUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenContactIdsIsNull() {
        final GitLabWorkItemWidgetCrmContactsUpdateInputBuilder builder =
                GitLabWorkItemWidgetCrmContactsUpdateInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetCrmContactsUpdateInput())
                        .contactIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("contactIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetCrmContactsUpdateInput input =
                GitLabWorkItemWidgetCrmContactsUpdateInputBuilder.builder()
                        .contactIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("contactIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetCrmContactsUpdateInput input =
                GitLabWorkItemWidgetCrmContactsUpdateInputBuilder.builder()
                        .contactIds(List.of("x"))
                        .operationMode(GitLabMutationOperationMode.REPLACE)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("contactIds", List.of("x")), entry("operationMode", "REPLACE"));
    }
}
