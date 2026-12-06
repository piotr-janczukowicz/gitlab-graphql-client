package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyTrackedRefSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"isDefault\":true" + "," + "\"name\":\"x\""
            + "," + "\"refType\":\"BRANCH\"" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyTrackedRefSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.isDefault());
        values.add(selector.name());
        values.add(selector.refType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyTrackedRefSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyTrackedRefSelectorImpl::new,
                GitLabDependencyTrackedRefSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", GitLabSecurityTrackedRefType.BRANCH);
    }
}
