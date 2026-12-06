package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRequirementPermissionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"adminRequirement\":true" + "," + "\"createRequirement\":true" + "," + "\"destroyRequirement\":true"
                    + "," + "\"readRequirement\":true" + "," + "\"updateRequirement\":true" + "}";

    private static List<Object> readWithArguments(final GitLabRequirementPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminRequirement());
        values.add(selector.createRequirement());
        values.add(selector.destroyRequirement());
        values.add(selector.readRequirement());
        values.add(selector.updateRequirement());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRequirementPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRequirementPermissionsSelectorImpl::new,
                GitLabRequirementPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true);
    }
}
