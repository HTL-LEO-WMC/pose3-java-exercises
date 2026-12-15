package at.htlleonding.shop;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

/** Everything tagged fast in this package, as one runnable unit. Needs junit-platform-suite. */
@Suite
@SuiteDisplayName("Fast shop tests")
@SelectPackages("at.htlleonding.shop")
@IncludeTags("fast")
class FastSuite {
}
